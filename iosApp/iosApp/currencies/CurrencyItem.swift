//
//  CurrencyItem.swift
//  iosApp
//
//  Created by Ola Dahl on 2026-01-15.
//

import SwiftUI

struct CurrencyItem: View {
    let currency: CurrencyUI
    
    var body: some View {
        Button {
            
        } label: {
            HStack {
                Image(currency.flagName)
                    .resizable()
                    .frame(width: 48, height: 48)
                
                Text(currency.country)
                    .padding(.horizontal, 8)
                
                Spacer()
                
                Text(currency.code)
                    .font(.subheadline)
                    .fontWeight(.medium)
            }
        }
        .foregroundStyle(Color.black)
    }
}

#Preview {
    CurrencyItem(
        currency: CurrencyUI(
            code: "USD",
            rate: 1.0,
            country: "United States",
            flagName: "afghanistan"
        )
    )
}
