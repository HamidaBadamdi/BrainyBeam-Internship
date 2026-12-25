
import 'package:dio/dio.dart';

class AppConfigService {
  final Dio _dio;

  AppConfigService(this._dio);

  Future<Response<dynamic>> fetchAppConfig() async {
    try {
      final response = await _dio.get('/api/app/config');

      return response;
    } on DioException {
      rethrow;
    }
  }
}
