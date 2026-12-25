import 'package:flutter/material.dart';
import '../models/user_model.dart';
import '../services/shared_pref_service.dart';
import '../utils/app_dialog.dart';

class UpdateProfileScreen extends StatefulWidget {
  const UpdateProfileScreen({super.key});

  @override
  State<UpdateProfileScreen> createState() {
    return _UpdateProfileScreenState();
  }
}

class _UpdateProfileScreenState extends State<UpdateProfileScreen> {
  final _formKey = GlobalKey<FormState>();

  final nameController = TextEditingController();
  final emailController = TextEditingController();
  final passwordController = TextEditingController();

  @override
  void initState() {
    super.initState();
    loadUserData();
  }

  Future<void> loadUserData() async {
    final user = await SharedPrefService.getUser();

    if (!mounted || user == null) return;

    nameController.text = user.name;
    emailController.text = user.email;
    passwordController.text = user.password;
  }


Future<void> updateProfile() async {
  if (!_formKey.currentState!.validate()) {
    return;
  }

  final updatedUser = UserModel(
    name: nameController.text.trim(),
    email: emailController.text.trim(),
    password: passwordController.text,
  );

  await SharedPrefService.updateUser(updatedUser);

  if (!mounted) return;

await SharedPrefService.updateUser(updatedUser);

if (!mounted) return;

await AppDialog.showMessage(
  context: context,
  title: 'Profile Updated!',
  message: 'Your profile has been updated successfully.',
  isSuccess: true,
);

if (!mounted) return;

Navigator.pop(context, true);

}
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Update Profile'),
        centerTitle: true,
      ),
      body: SingleChildScrollView(
        padding: const EdgeInsets.all(20),
        child: Form(
          key: _formKey,
          child: Column(
            children: [
TextFormField(
  controller: nameController,
  decoration: const InputDecoration(
    labelText: 'Name',
    border: OutlineInputBorder(),
    prefixIcon: Icon(Icons.person),
  ),
  validator: (value) {
    if (value == null || value.trim().isEmpty) {
      return 'Please enter your name';
    }

    return null;
  },
),

const SizedBox(height: 20),

             TextFormField(
  controller: emailController,
  keyboardType: TextInputType.emailAddress,
  decoration: const InputDecoration(
    labelText: 'Email',
    border: OutlineInputBorder(),
    prefixIcon: Icon(Icons.email),
  ),
  validator: (value) {
    if (value == null || value.trim().isEmpty) {
      return 'Please enter your email';
    }

    if (!RegExp(r'^[^@]+@[^@]+\.[^@]+$')
        .hasMatch(value.trim())) {
      return 'Please enter a valid email';
    }

    return null;
  },
),

const SizedBox(height: 20),

              TextFormField(
  controller: passwordController,
  obscureText: true,
  decoration: const InputDecoration(
    labelText: 'Password',
    border: OutlineInputBorder(),
    prefixIcon: Icon(Icons.lock),
  ),
  validator: (value) {
    if (value == null || value.length < 6) {
      return 'Password must be at least 6 characters';
    }

    return null;
  },
),

const SizedBox(height: 25),

            SizedBox(
  width: double.infinity,
  child: ElevatedButton(
    onPressed: updateProfile,
    child: const Text('Update Profile'),
  ),
),
            ],
          ),
        ),
      ),
    );
  }

  @override
  void dispose() {
    nameController.dispose();
    emailController.dispose();
    passwordController.dispose();
    super.dispose();
  }
}