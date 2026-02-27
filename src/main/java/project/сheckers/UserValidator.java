package project.сheckers;

import project.model.User;

import java.util.Map;

public class UserValidator {

    public static boolean validateUser(Map<Integer, User> userMap, String login) {
        for (User user : userMap.values()) {
            if (user.getLogin().equals(login)) {
                return true;
            }
        }
        return false;
    }

    public static boolean validateUser(Map<Integer, User> userMap, int userId) {
        if (userMap.containsKey(userId)) {
            return true;
        }
        return false;
    }
}
