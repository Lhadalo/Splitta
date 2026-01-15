import SwiftUI
import Shared

@main
struct iOSApp: App {
    
    init() {
        DependencyKt.doInitKoin()
    }
    
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
