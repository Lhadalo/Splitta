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
    
    var body: some View {
        VStack {
            ScrollView {
                LazyVStack {
                    ForEach(viewModel.currencies, id: \.code) { currency in
                        CurrencyItem(currency: currency)
                    }
                }
                .padding(16)
            }
            if viewModel.isLoading {
                ProgressView()
            }
        }
        .navigationTitle("Currencies")
    }
}

#Preview {
    CurrenciesView()
}
