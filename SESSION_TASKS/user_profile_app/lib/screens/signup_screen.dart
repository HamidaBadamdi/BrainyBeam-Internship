import 'package:flutter/material.dart';
import '../models/user_model.dart';
import '../services/shared_pref_service.dart';
import 'login_screen.dart';
import '../utils/app_dialog.dart';

class SignupScreen extends StatefulWidget {
  const SignupScreen({super.key});

  @override
  State<SignupScreen> createState() {
    return _SignupScreenState();
  }
}

class _SignupScreenState extends State<SignupScreen> {


final _formKey = GlobalKey<FormState>();

final nameController = TextEditingController();
final emailController = TextEditingController();
final passwordController = TextEditingController();
final confirmPasswordController = TextEditingController();



Future<void> signup() async {
  if (!_formKey.currentState!.validate()) {
    return;
  }

  final user = UserModel(
    name: nameController.text.trim(),
    email: emailController.text.trim(),
    password: passwordController.text,
  );

  await SharedPrefService.saveUser(user);

  if (!mounted) return;

  await AppDialog.showMessage(
    context: context,
    title: 'Registration Successful!',
    message: 'Your account has been created. Please login.',
    isSuccess: true,
  );

  if (!mounted) return;

  Navigator.pushReplacement(
    context,
    MaterialPageRoute(
      builder: (context) => const LoginScreen(),
    ),
  );
}

  @override
  Widget build(BuildContext context) {
   
return Scaffold(
  appBar: AppBar(
    title: const Text('Signup'),
    centerTitle: true,
  ),

  body: SingleChildScrollView(
    padding: const EdgeInsets.all(20),

    child: Form(
      key: _formKey,

      child: Column(
        children: [

          const SizedBox(height: 25),

          const Text(
            'Create Account',
            style: TextStyle(
              fontSize: 26,
              fontWeight: FontWeight.bold,
            ),
          ),

          const SizedBox(height: 25),

          // Name field
          TextFormField(
            controller: nameController,
            decoration: const InputDecoration(
              labelText: 'Full Name',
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

          const SizedBox(height: 15),

          // Email field
          TextFormField(
            controller: emailController,
            keyboardType: TextInputType.emailAddress,
            decoration: const InputDecoration(
              labelText: 'Email Address',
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

          const SizedBox(height: 15),

          // Password field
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

          const SizedBox(height: 15),

          // Confirm password field
          TextFormField(
            controller: confirmPasswordController,
            obscureText: true,
            decoration: const InputDecoration(
              labelText: 'Confirm Password',
              border: OutlineInputBorder(),
              prefixIcon: Icon(Icons.lock_outline),
            ),
            validator: (value) {
  if (value == null || value.isEmpty) {
    return 'Please confirm your password';
  }

  if (value != passwordController.text) {
    return 'Passwords do not match';
  }

  return null;
},
          ),

          const SizedBox(height: 25),

          SizedBox(
            width: double.infinity,
            height: 50,

            child: ElevatedButton(
  onPressed: signup,
  child: const Text('Sign Up'),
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
  confirmPasswordController.dispose();

  super.dispose();
}

}
