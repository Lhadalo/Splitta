//
//  CurrencyUI.swift
//  iosApp
//
//  Created by Ola Dahl on 2026-01-16.
//

import Foundation
import Shared

struct CurrencyUI {
    let code: String
    let rate: Double
    let country: String
    let flagName: String
}

extension Currency {
    func mapToCurrencyUI() -> CurrencyUI {
        let currencyCode = CurrencyCode.allCases.first { code in
            code.name == self.code
        }
        
        return CurrencyUI(
            code: self.code,
            rate: self.rate,
            country: currencyCode?.country ?? "",
            flagName: currencyCode?.flag.mapToFlagName() ?? "")
    }
}
