package org.example.exception;

public class MessageErrors {
   public static String getMessage(ErrorCodes code) {
      return switch (code) {
         case CUSTOMER_NOT_FOUND -> "کاربر مد نظر یافت نشد";
         case INSUFFICIENT_FUNDS -> "موجودی حساب کافی نیست";
         case ACCOUNT_NOT_FOUND -> "حساب بانکی مشتری یافت نشد";
         case INVALID_AMOUNT -> "مبلغ انتقال نامعتبر است";
         case SAME_ACCOUNT_TRANSFER -> "فرستنده و گیرنده نمی‌تواند یک نفر باشد";
      };
   }
}
