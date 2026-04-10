package com.example.config;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

import io.github.cdimascio.dotenv.Dotenv;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public final class JpaUtil {

    private static final EntityManagerFactory EMF = createFactory();

    private JpaUtil() {
    }

    public static EntityManagerFactory getEntityManagerFactory() {
        return EMF;
    }

    public static void close() {
        if (EMF.isOpen()) {
            EMF.close();
        }
    }

    private static EntityManagerFactory createFactory() {
        Map<String, String> props = new HashMap<>();

        Dotenv dotenv = Dotenv.configure()
                .ignoreIfMissing()
                .ignoreIfMalformed()
                .load();

        String rawConnString = firstNonBlank(dotenv, "SUPABASE_CONNECTION_STRING");
        String url = firstNonBlank(dotenv, "SUPABASE_DB_URL", "DB_URL");
        String user = firstNonBlank(dotenv, "SUPABASE_DB_USER", "DB_USER");
        String password = firstNonBlank(dotenv, "SUPABASE_DB_PASSWORD", "DB_PASSWORD");

        if ((url == null || user == null || password == null) && rawConnString != null) {
            ParsedConnection parsed = parseSupabaseConnectionString(rawConnString);
            url = url != null ? url : parsed.jdbcUrl();
            user = user != null ? user : parsed.user();
            password = password != null ? password : parsed.password();
        }

        if (url != null) {
            props.put("jakarta.persistence.jdbc.url", url);
        }
        if (user != null) {
            props.put("jakarta.persistence.jdbc.user", user);
        }
        if (password != null) {
            props.put("jakarta.persistence.jdbc.password", password);
        }

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("lp1PU", props);
        return emf;
    }

    private static String firstNonBlank(Dotenv dotenv, String... keys) {
        for (String key : keys) {
            String value = System.getenv(key);
            if (value == null || value.isBlank()) {
                value = dotenv.get(key);
            }
            if (value != null && !value.isBlank()) {
                return value;
            }
        }
        return null;
    }

    private static ParsedConnection parseSupabaseConnectionString(String connString) {
        URI uri = URI.create(connString);

        String userInfo = uri.getUserInfo();
        if (userInfo == null || !userInfo.contains(":")) {
            throw new IllegalArgumentException("SUPABASE_CONNECTION_STRING invalida.");
        }

        String[] credentials = userInfo.split(":", 2);
        String user = credentials[0];
        String password = credentials[1];

        String jdbcUrl = "jdbc:postgresql://" + uri.getHost() + ":" + uri.getPort() + uri.getPath();
        if (uri.getQuery() == null || uri.getQuery().isBlank()) {
            jdbcUrl += "?sslmode=require";
        } else {
            jdbcUrl += "?" + uri.getQuery();
        }

        return new ParsedConnection(jdbcUrl, user, password);
    }

    private record ParsedConnection(String jdbcUrl, String user, String password) {
    }
}
