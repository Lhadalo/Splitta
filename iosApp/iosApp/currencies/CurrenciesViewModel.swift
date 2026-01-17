//
//  CurrenciesViewModel.swift
//  iosApp
//
//  Created by Ola Dahl on 2026-01-15.
//

import Foundation
import Shared

@MainActor
class CurrenciesViewModel: ObservableObject {
    private let repository = DependencyHelper().repository
    
    @Published
    var isLoading: Bool = false
    
    @Published
    var currencies: [CurrencyUI] = []

    init() {
        Task {
            await loadExchangeRates()
        }
    }

    private func loadExchangeRates() async {
        isLoading = true
        let result = try? await repository.getLatestExchangeRates()
        if let result {
            if let error = result.error {
                isLoading = false
                print("Got error: \(error.message ?? "Unknown error")")
            } else if let data = result.currencies {
                isLoading = false
                currencies = data.map { $0.mapToCurrencyUI() }
            }
        }
    }
}
