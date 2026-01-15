//
//  CurrenciesView.swift
//  iosApp
//
//  Created by Ola Dahl on 2026-01-15.
//

import SwiftUI
import Shared

struct CurrenciesView: View {
    @ObservedObject
    private var viewModel = CurrenciesViewModel()
    
    init() {
        
        
    }
    
    var body: some View {
        VStack {
            
        }
        .navigationTitle("Currencies")
    }
}

#Preview {
    CurrenciesView()
}
