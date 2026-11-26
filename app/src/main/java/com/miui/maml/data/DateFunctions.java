/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.annotation.RequiresApi
 *  com.miui.maml.data.Expression
 *  com.miui.maml.data.Expression$FunctionExpression
 *  com.miui.maml.data.Expression$FunctionImpl
 *  com.miui.maml.data.Variables
 *  com.miui.maml.util.Utils
 */
package com.miui.maml.data;

import androidx.annotation.RequiresApi;
import com.miui.maml.data.Expression;
import com.miui.maml.data.Variables;
import com.miui.maml.util.Utils;
import java.time.Instant;
import java.time.LocalDate;
import java.time.Month;
import java.time.ZoneId;
import java.time.chrono.IsoChronology;
import java.time.temporal.ChronoUnit;

@RequiresApi
public class DateFunctions
extends Expression.FunctionImpl {
    public static final int REPEAT_MONTH = 2;
    public static final int REPEAT_NO = 0;
    public static final int REPEAT_WEEK = 3;
    public static final int REPEAT_YEAR = 1;

    public DateFunctions(int n) {
        super(n);
    }

    private LocalDate changeYear(LocalDate localDate, int n) {
        int n2 = !IsoChronology.INSTANCE.isLeapYear(n) && localDate.getMonthValue() == 2 && localDate.getDayOfMonth() == 29 ? 1 : 0;
        Month month = localDate.getMonth();
        n2 = n2 != 0 ? localDate.getDayOfMonth() - 1 : localDate.getDayOfMonth();
        return LocalDate.of(n, month, n2);
    }

    private long diffDateMonth(LocalDate localDate, LocalDate localDate2) {
        int n = localDate.getDayOfMonth();
        int n2 = localDate2.lengthOfMonth();
        int n3 = localDate2.getDayOfMonth();
        int n4 = n2 - n3;
        int n5 = localDate2.plusMonths(1L).lengthOfMonth();
        if (n >= n3) {
            if (n > n2) {
                return n4;
            }
            return n - n3;
        }
        if (n > n5) {
            return n4 + n5;
        }
        return n4 + n;
    }

    private long diffDateYear(LocalDate localDate, LocalDate localDate2) {
        if (localDate.getMonthValue() <= localDate2.getMonthValue() && (localDate.getMonthValue() != localDate2.getMonthValue() || localDate.getDayOfMonth() < localDate2.getDayOfMonth())) {
            localDate = this.changeYear(localDate, localDate2.getYear() + 1);
            return ChronoUnit.DAYS.between(localDate2, localDate);
        }
        localDate = this.changeYear(localDate, localDate2.getYear());
        if (!localDate2.isLeapYear() && localDate.getMonth() == Month.FEBRUARY && localDate.getDayOfMonth() == 29) {
            return localDate.getDayOfYear() - 1 - localDate2.getDayOfYear();
        }
        return localDate.getDayOfYear() - localDate2.getDayOfYear();
    }

    public static void load() {
        Expression.FunctionExpression.registerFunction((String)"diffDate", (Expression.FunctionImpl)new DateFunctions(3));
    }

    @RequiresApi
    public long diffDate(long l, long l2, int n) {
        return this.diffDate(this.long2LocalDate(l), this.long2LocalDate(l2), n);
    }

    @RequiresApi
    public long diffDate(LocalDate localDate, LocalDate localDate2, int n) {
        if (1 == n) {
            return this.diffDateYear(localDate, localDate2);
        }
        if (2 == n) {
            return this.diffDateMonth(localDate, localDate2);
        }
        if (3 == n) {
            int n2;
            n = localDate.getDayOfWeek().getValue();
            if (n >= (n2 = localDate2.getDayOfWeek().getValue())) {
                return n - n2;
            }
            return n + 7 - n2;
        }
        return localDate.toEpochDay() - localDate2.toEpochDay();
    }

    public double evaluate(Expression[] expressionArray, Variables variables) {
        return this.diffDate((long)expressionArray[0].evaluate(), (long)expressionArray[1].evaluate(), (int)expressionArray[2].evaluate());
    }

    public String evaluateStr(Expression[] expressionArray, Variables variables) {
        return Utils.doubleToString((double)this.evaluate(expressionArray, variables));
    }

    @RequiresApi
    public long localDate2Long(LocalDate localDate) {
        return localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @RequiresApi
    public LocalDate long2LocalDate(long l) {
        return Instant.ofEpochMilli(l).atZone(ZoneId.systemDefault()).toLocalDate();
    }
}

