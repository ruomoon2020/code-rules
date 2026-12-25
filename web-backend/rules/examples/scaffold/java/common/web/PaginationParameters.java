package com.company.product.common.web;

import com.company.product.common.exception.BusinessException;
import com.company.product.common.exception.ErrorCodes;
import jakarta.servlet.http.HttpServletRequest;

/** Validates pagination parameters at the HTTP boundary. */
public final class PaginationParameters {

    private PaginationParameters() {
    }

    public static void rejectLegacyPage(HttpServletRequest request) {
        if (request.getParameterMap().containsKey("page") || request.getParameterMap().containsKey("pageNo")) {
            throw new BusinessException(ErrorCodes.VALIDATION_FAILED, "分页页码请使用 pageNum");
        }
    }
}
