
class Permissions {

    static int grant(int current, int flag) {
        return current | flag;
    }

    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    static String describe(int current) {
        String result = "";

        if (has(current, 1))
            result += "ENTER|";

        if (has(current, 2))
            result += "LOCK|";

        if (has(current, 4))
            result += "GUEST|";

        if (has(current, 8))
            result += "FREEZE|";

        if (result.equals(""))
            return "NO PERMISSIONS";

        return result.substring(0, result.length() - 1);
    }

    public static void main(String[] args) {

        int permission = 0;

        // Grant ENTER
        permission = grant(permission, 1);
        System.out.println(describe(permission));

        // Grant GUEST
        permission = grant(permission, 4);
        System.out.println(describe(permission));

        // Toggle LOCK
        permission = toggle(permission, 2);
        System.out.println(describe(permission));

        // Revoke ENTER
        permission = revoke(permission, 1);
        System.out.println(describe(permission));
    }
}
