package com.leeweeder.finlog.domain.use_case.account

sealed interface AccountFormError {
    sealed interface NameError : AccountFormError {
        data object NameTaken : NameError
        data object BlankName : NameError
        data object TooLong : NameError
    }

    data object DecimalPlacesNotInRange : AccountFormError
}