
import 'package:flutter_test/flutter_test.dart';
import 'package:compsci_trail/main.dart';

void main() {
  testWidgets('CompSciTrail home screen loads',
      (WidgetTester tester) async {
    await tester.pumpWidget(const CompSciTrailApp());

    await tester.pumpAndSettle();

    expect(
      find.text('Welcome to CompSciTrail!'),
      findsOneWidget,
    );
  });
}
