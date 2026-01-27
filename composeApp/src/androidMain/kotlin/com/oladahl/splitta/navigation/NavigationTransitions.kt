@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package com.oladahl.splitta.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MotionScheme
import androidx.navigation3.ui.NavDisplay

const val defaultDuration = 350

fun <T> AnimatedContentTransitionScope<T>.slideUpEnterTransition(): EnterTransition {
    return slideIntoContainer(
        towards = AnimatedContentTransitionScope.SlideDirection.Up,
        animationSpec = tween(defaultDuration)
    )
}


fun <T> AnimatedContentTransitionScope<T>.slideEnterTransition(): EnterTransition {
    return slideIntoContainer(
        towards = AnimatedContentTransitionScope.SlideDirection.Start,
        animationSpec = MotionScheme.standard().defaultSpatialSpec()
    ) + fadeIn()
}

fun fadeEnterTransition(): EnterTransition {
    return fadeIn(animationSpec = tween(defaultDuration))
}

fun <T> AnimatedContentTransitionScope<T>.slideExitTransition(): ExitTransition {
    return slideOutOfContainer(
        towards = AnimatedContentTransitionScope.SlideDirection.Start,
        animationSpec = MotionScheme.standard().defaultSpatialSpec(),
        targetOffset = { -100 }
    )
}

fun <T> AnimatedContentTransitionScope<T>.slideDownExitTransition(): ExitTransition {
    return slideOutOfContainer(
        towards = AnimatedContentTransitionScope.SlideDirection.Down,
        animationSpec = tween(defaultDuration),
    )
}

fun fadeExitTransition(): ExitTransition {
    return fadeOut(animationSpec = tween(defaultDuration))
}

fun <T> AnimatedContentTransitionScope<T>.slidePopEnterTransition(): EnterTransition {
    return slideIntoContainer(
        towards = AnimatedContentTransitionScope.SlideDirection.End,
        animationSpec = MotionScheme.standard().slowSpatialSpec(),
        initialOffset = { -100 }
    )
}

fun <T> AnimatedContentTransitionScope<T>.slidePopExitTransition(): ExitTransition {
    return slideOutOfContainer(
        towards = AnimatedContentTransitionScope.SlideDirection.End,
        animationSpec = MotionScheme.standard().slowSpatialSpec(),
        targetOffset = { it  }
    )
}

fun <T> AnimatedContentTransitionScope<T>.slidePopExitTransitionNoFade(): ExitTransition {
    return slideOutOfContainer(
        towards = AnimatedContentTransitionScope.SlideDirection.End,
        animationSpec = tween(defaultDuration)
    )
}


fun fadeTransitionMetadata(): Map<String, Any> {
    return NavDisplay.transitionSpec {
        fadeIn() togetherWith fadeOut()
    } + NavDisplay.popTransitionSpec {
        fadeIn() togetherWith fadeOut()
    } + NavDisplay.predictivePopTransitionSpec {
        fadeIn() togetherWith fadeOut()
    }
}