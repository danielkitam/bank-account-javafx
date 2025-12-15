package src;

import java.io.*;
import java.lang.reflect.Type;
import java.util.*;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

public class Database {
    private static final String FILE_NAME = "users.json";
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static List<User> loadUsers() {
        try (Reader reader = new FileReader(FILE_NAME)) {
            Type listType = new TypeToken<List<User>>() {
            }.getType();
            List<User> users = gson.fromJson(reader, listType);
            return users == null ? new ArrayList<>() : users;
        } catch (FileNotFoundException e) {
            // No file yet -> return empty list
            return new ArrayList<>();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static void saveUsers(List<User> users) {
        try (Writer writer = new FileWriter(FILE_NAME)) {
            gson.toJson(users, writer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void addUser(User user) {
        List<User> users = loadUsers();
        users.add(user);
        saveUsers(users);
    }

    // replace or add user by username
    public static void updateUser(User user) {
        List<User> users = loadUsers();
        boolean found = false;
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUsername().equals(user.getUsername())) {
                users.set(i, user);
                found = true;
                break;
            }
        }
        if (!found)
            users.add(user);
        saveUsers(users);
    }

    // optional helper: find user
    public static User findUserByUsername(String username) {
        for (User u : loadUsers()) {
            if (u.getUsername().equals(username))
                return u;
        }
        return null;
    }

    public static User findUserByEmail(String email) {
        for (User u : loadUsers()) {
            if (u.getEmail().equalsIgnoreCase(email))
                return u;
        }
        return null;
    }

    public static User findUserByPhone(String phone) {
        for (User u : loadUsers()) {
            if (u.getPhone().equals(phone))
                return u;
        }
        return null;
    }

}
