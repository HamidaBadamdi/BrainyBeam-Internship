
import 'package:dio/dio.dart';

class ApiClient {
  late final Dio dio;

  ApiClient() {
    dio = Dio(
      BaseOptions(
        // dummy url...
        baseUrl: 'https://example.com',

        connectTimeout: const Duration(seconds: 15),
        receiveTimeout: const Duration(seconds: 15),

        headers: {
          'Accept': 'application/json',
          'Content-Type': 'application/json',
        },
      ),
    );
  }
}
