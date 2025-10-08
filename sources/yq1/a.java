package yq1;

import android.app.ActionBar;
import android.app.Activity;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import v55.n0;

/* loaded from: classes11.dex */
public abstract class a {

    /* renamed from: a */
    public static final Class f438677a;

    /* renamed from: b */
    public static final n0 f438678b;

    static {
        new b(8);
        f438677a = Object.class;
        f438678b = new n0(new a$$a());
    }

    public static String a(Activity activity) {
        Object objInvoke;
        CharSequence charSequence;
        try {
            ActionBar actionBar = activity.getActionBar();
            if (actionBar == null) {
                n0 n0Var = f438678b;
                if (n0Var.b() != f438677a && ((Class) n0Var.b()).isInstance(activity) && (objInvoke = activity.getClass().getMethod("getSupportActionBar", new Class[0]).invoke(activity, new Object[0])) != null && (charSequence = (CharSequence) objInvoke.getClass().getMethod("getTitle", new Class[0]).invoke(objInvoke, new Object[0])) != null) {
                    return charSequence.toString();
                }
            } else if (!TextUtils.isEmpty(actionBar.getTitle())) {
                return actionBar.getTitle().toString();
            }
        } catch (Exception e16) {
            m2.e("Amoeba.UIPropertyUtils", "[getToolBarTitle] throw Exception : " + e16.getMessage(), null);
        }
        return null;
    }
}
