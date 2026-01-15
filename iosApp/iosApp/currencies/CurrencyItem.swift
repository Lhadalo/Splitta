//
//  CurrencyItem.swift
//  iosApp
//
//  Created by Ola Dahl on 2026-01-15.
//

import SwiftUI

struct CurrencyItem: View {
    var body: some View {
        Button {
            
        } label: {
            HStack {
                Image("afghanistan")
                    .resizable()
                    .frame(width: 48, height: 48)
                
                Text("Afghanistan")
                
                Spacer()
                
                Text("AFN")
                    .font(.subheadline)
                    .fontWeight(.medium)
            }
        }
        .foregroundStyle(Color.black)
    }
}

#Preview {
    CurrencyItem()
}
