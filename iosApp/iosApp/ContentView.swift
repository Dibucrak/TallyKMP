import SwiftUI
import ComposeApp

struct ComposeView: UIViewControllerRepresentable {
    @Binding var isDarkTheme: Bool

    func makeUIViewController(context: Context) -> UIViewController {
        MainViewControllerKt.MainViewController { isDark in
            DispatchQueue.main.async {
                self.isDarkTheme = isDark.boolValue
            }
        }
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {}
}

struct ContentView: View {
    @State private var isDarkTheme: Bool = false

    var body: some View {
        ComposeView(isDarkTheme: $isDarkTheme)
            .ignoresSafeArea()
            .preferredColorScheme(isDarkTheme ? .dark : .light)
    }
}
