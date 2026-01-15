//
//  CurrenciesViewModel.swift
//  iosApp
//
//  Created by Ola Dahl on 2026-01-15.
//

import Foundation
import Shared

class CurrenciesViewModel: ObservableObject {
    let repository = DependencyHelper().repository

    init() {
        
    }

    private func loadExchangeRates() async {
        /*
        let result = try? await repository.getLatestExchangeRates()
        if let result {
            if let error = result.error {
                
            } else if let data = result.currencies {
                
            }
        }
         */
    }
}
