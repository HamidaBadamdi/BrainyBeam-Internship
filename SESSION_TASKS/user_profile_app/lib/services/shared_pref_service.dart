
import 'dart:convert';
import 'package:shared_preferences/shared_preferences.dart';
import '../models/user_model.dart';

class SharedPrefService {
  static const String userKey = 'user_data';
  static const String loginKey = 'is_logged_in';

  // Save User
  static Future<void> saveUser(UserModel user) async {
    final prefs = await SharedPreferences.getInstance();

    String userData = jsonEncode(user.toMap());

    await prefs.setString(userKey, userData);
  }

  // Get User
  static Future<UserModel?> getUser() async {
    final prefs = await SharedPreferences.getInstance();

    String? userData = prefs.getString(userKey);

    if (userData == null) {
      return null;
    }

    Map<String, dynamic> data = jsonDecode(userData);

    return UserModel.fromMap(data);
  }

  // Login
  static Future<bool> login(String email, String password) async {
    final user = await getUser();

    if (user == null) {
      return false;
    }

    if (user.email.toLowerCase() == email.trim().toLowerCase() &&
        user.password == password) {
      final prefs = await SharedPreferences.getInstance();

      await prefs.setBool(loginKey, true);

      return true;
    }

    return false;
  }

  // Check Login Status
  static Future<bool> isLoggedIn() async {
    final prefs = await SharedPreferences.getInstance();

    return prefs.getBool(loginKey) ?? false;
  }

  // Update User
  static Future<void> updateUser(UserModel user) async {
    final prefs = await SharedPreferences.getInstance();

    await prefs.setString(
      userKey,
      jsonEncode(user.toMap()),
    );
  }

  // Delete User
  static Future<void> deleteUser() async {
    final prefs = await SharedPreferences.getInstance();

    await prefs.remove(userKey);
    await prefs.remove(loginKey);
  }

  // Logout
  static Future<void> logout() async {
    final prefs = await SharedPreferences.getInstance();

    await prefs.setBool(loginKey, false);
  }
}
