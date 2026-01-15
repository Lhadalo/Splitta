//
//  NetworkResultMapper.swift
//  iosApp
//
//  Created by Ola Dahl on 2026-01-15.
//

import SwiftUI
import Shared

enum KNetworkResult<T: AnyObject> {
    case success(T)
    case error(String)
}

protocol KotlinSealedMappable {
    associatedtype SwiftEnum
    static func map(from kotlin: AnyObject) -> SwiftEnum
}

// struct NetworkResultMapper<T: AnyObject>: KotlinSealedMappable {
//     static func map(from kotlin: AnyObject) -> KNetworkResult<T> {
//         switch kotlin {
//         case let success as NetworkResultSuccess<T>:
//             return .success(success.data)
//         case let error as NetworkResultError<T>:
//             return .error(error.exception.message ?? "")
//         default:
//             fatalError("")
//         }
//     }
// }
