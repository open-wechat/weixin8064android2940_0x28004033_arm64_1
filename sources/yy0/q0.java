package yy0;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public abstract class q0 {
    public static boolean a(Context context, String str) {
        Account[] accountArrB = b(context);
        if (accountArrB != null && accountArrB.length != 0) {
            for (Account account : accountArrB) {
                if (account.name.equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Account[] b(Context context) {
        try {
            return AccountManager.get(context).getAccountsByType("com.tencent.mm.account");
        } catch (Exception e16) {
            m2.e("MicroMsg.MMAccountManager", "get all accounts failed", null);
            m2.n("MicroMsg.MMAccountManager", e16, "", new Object[0]);
            return null;
        }
    }

    public static String c(Context context) {
        if (!rg0.j1.a()) {
            m2.e("MicroMsg.MMAccountManager", "getCurrentAccountName MMCore.acc Not Ready", null);
            return "";
        }
        String strD = (String) rg0.j1.u().d().l(4, null);
        if (x8.K0(strD)) {
            strD = nt0.w1.d();
            if (x8.K0(strD)) {
                strD = nt0.w1.s();
                if (x8.K0(strD) || d3.y3(strD)) {
                    strD = "";
                }
            }
        }
        try {
            return Pattern.compile("[`~!@#$%^&*()+=|{}':;',//[//].<>/?~\uff01@#\u00a5\uffe5%\u2026\u2026&*\uff08\uff09\u2014\u2014+|{}\u3010\u3011\u2018\uff1b\uff1a\u201d\u201c\u2019\u3002\uff0c\u3001\uff1f]").matcher(strD).replaceAll("_").trim();
        } catch (Exception e16) {
            m2.e("MicroMsg.MMAccountManager", "stringFilter failed, %s, %s", strD, e16.getMessage());
            m2.n("MicroMsg.MMAccountManager", e16, "", new Object[0]);
            return strD;
        }
    }

    public static boolean d(Context context) {
        boolean zK0 = x8.K0(null);
        if (context == null) {
            m2.e("MicroMsg.MMAccountManager", "null context", null);
            return false;
        }
        try {
            Account[] accountArrB = b(context);
            if (accountArrB != null && accountArrB.length != 0) {
                AccountManager accountManager = AccountManager.get(context);
                for (Account account : accountArrB) {
                    if (zK0) {
                        accountManager.removeAccount(account, null, null);
                    } else if (account.name.equals(null)) {
                        accountManager.removeAccount(account, null, null);
                        m2.j("MicroMsg.MMAccountManager", "remove account success: " + ((String) null), null);
                    }
                }
            }
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.MMAccountManager", e16, "", new Object[0]);
            m2.e("MicroMsg.MMAccountManager", "exception in removeAccount() " + e16.getMessage(), null);
            return false;
        }
    }
}
