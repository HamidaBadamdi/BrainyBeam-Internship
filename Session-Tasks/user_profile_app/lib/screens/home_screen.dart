import 'package:flutter/material.dart';
import '../models/user_model.dart';
import '../services/shared_pref_service.dart';
import 'login_screen.dart';
import 'update_profile_screen.dart';
import 'signup_screen.dart';
import '../utils/app_dialog.dart';

class HomeScreen extends StatefulWidget {
  const HomeScreen({super.key});

  @override
  State<HomeScreen> createState() {
    return _HomeScreenState();
  }
}

class _HomeScreenState extends State<HomeScreen> {
  UserModel? user;

  @override
  void initState() {
    super.initState();
    loadUser();
  }

  Future<void> loadUser() async {
    final savedUser = await SharedPrefService.getUser();

    if (!mounted) return;

    setState(() {
      user = savedUser;
    });
  }

  
Future<void> logout() async {
  final confirm = await AppDialog.showConfirmation(
    context: context,
    title: 'Logout?',
    message: 'Are you sure you want to logout?',
  );

  if (!confirm || !mounted) return;

  await SharedPrefService.logout();

  if (!mounted) return;

  await AppDialog.showMessage(
    context: context,
    title: 'Logout Successful!',
    message: 'You have been logged out successfully.',
    isSuccess: true,
  );

  if (!mounted) return;

  Navigator.pushAndRemoveUntil(
    context,
    MaterialPageRoute(
      builder: (context) => const LoginScreen(),
    ),
    (route) => false,
  );
}


Future<void> deleteProfile() async {
  final confirm = await AppDialog.showConfirmation(
    context: context,
    title: 'Delete Profile?',
    message: 'Are you sure you want to permanently delete your profile?',
  );

  if (!confirm || !mounted) return;

  await SharedPrefService.deleteUser();

  if (!mounted) return;

  await AppDialog.showMessage(
    context: context,
    title: 'Profile Deleted!',
    message: 'Your profile has been deleted successfully.',
    isSuccess: true,
  );

  if (!mounted) return;

  Navigator.pushAndRemoveUntil(
    context,
    MaterialPageRoute(
      builder: (context) => const SignupScreen(),
    ),
    (route) => false,
  );
}

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Home'),
        centerTitle: true,
      ),
      body: Center(
        child: user == null
            ? const CircularProgressIndicator()
            : Column(
  mainAxisAlignment: MainAxisAlignment.center,
  children: [
    const Icon(
      Icons.account_circle,
      size: 100,
    ),

    const SizedBox(height: 20),

    Text(
      'Welcome, ${user!.name}!',
      style: const TextStyle(
        fontSize: 25,
        fontWeight: FontWeight.bold,
      ),
    ),

    const SizedBox(height: 15),

    Text('Name: ${user!.name}'),
    Text('Email: ${user!.email}'),
    const SizedBox(height: 20),

ElevatedButton.icon(
  onPressed: () async {
    final updated = await Navigator.push(
      context,
      MaterialPageRoute(
        builder: (context) => const UpdateProfileScreen(),
      ),
    );

    if (updated == true) {
      loadUser();
    }
  },
  icon: const Icon(Icons.edit),
  label: const Text('Update Profile'),
),

    const SizedBox(height: 30),

    SizedBox(
  width: 200,
  child: ElevatedButton.icon(
    onPressed: logout,
    icon: const Icon(Icons.logout),
    label: const Text('Logout'),
  ),
),

const SizedBox(height: 15),

SizedBox(
  width: 200,
  child: ElevatedButton.icon(
    onPressed: deleteProfile,
    icon: const Icon(Icons.delete),
    label: const Text('Delete Profile'),
    style: ElevatedButton.styleFrom(
      backgroundColor: Colors.red,
      foregroundColor: Colors.white,
    ),
  ),
),
  ],
),
      ),
    );
  }
}