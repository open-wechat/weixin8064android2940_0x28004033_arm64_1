package yd3;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.report.service.g0;
import java.util.regex.Pattern;
import oq4.l;

/* loaded from: classes10.dex */
public abstract class d {
    public static boolean a(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public static void b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_product_id", str);
        intent.putExtra("key_product_scene", 5);
        l.j(context, "product", ".ui.MallProductUI", intent, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(android.content.Context r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yd3.d.c(android.content.Context, java.lang.String):boolean");
    }

    public static void d(Boolean bool, String str, String str2, String str3, String str4) {
        if (bool.booleanValue()) {
            g0.INSTANCE.c(11030, str, "", str3, str4);
        } else {
            g0.INSTANCE.c(11030, str, str2, str3, str4);
        }
    }
}
