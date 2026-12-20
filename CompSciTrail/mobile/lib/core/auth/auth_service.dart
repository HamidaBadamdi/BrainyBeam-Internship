
import 'package:dio/dio.dart';

class AuthService {
  final Dio _dio;

  AuthService(this._dio);

  Future<Response<dynamic>> createSession(
    Map<String, dynamic> requestData,
  ) async {
    return await _dio.post(
      '/api/app/auth/session',
      data: requestData,
    );
  }
}
