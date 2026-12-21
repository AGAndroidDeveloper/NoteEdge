import SwiftUI
import Shared

@main
struct iOSApp: App {


    init() {
        IosKoinInitializerKt.doInitIosKoin()    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
