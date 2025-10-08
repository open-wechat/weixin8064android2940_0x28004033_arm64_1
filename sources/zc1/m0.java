package zc1;

import android.util.DisplayMetrics;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public abstract class m0 {

    /* renamed from: a */
    public static final DisplayMetrics f443509a = a3.f181960a.getResources().getDisplayMetrics();

    public static int a(int i16) {
        DisplayMetrics displayMetrics = f443509a;
        return displayMetrics == null ? i16 : (int) (displayMetrics.density * i16);
    }
}
