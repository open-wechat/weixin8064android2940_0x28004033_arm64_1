package yh;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes11.dex */
public abstract class c0 extends f0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f436672a;

    /* renamed from: b, reason: collision with root package name */
    public final SharedPreferences.Editor f436673b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f436674c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f436675d;

    public c0(Context context, long j16, String str, e0 e0Var) {
        super(e0Var);
        this.f436675d = context;
        this.f436672a = j16;
        String str2 = "Matrix_" + str + vi.m.b(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences(str2, 0);
        this.f436674c = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f436673b = sharedPreferences.edit();
        HashSet hashSet = sharedPreferences.getAll() != null ? new HashSet(sharedPreferences.getAll().keySet()) : null;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                try {
                    long j17 = sharedPreferences.getLong(str3, 0L);
                    long j18 = jCurrentTimeMillis - j17;
                    if (j17 <= 0 || j18 > this.f436672a) {
                        this.f436673b.remove(str3);
                    } else {
                        this.f436674c.put(str3, Long.valueOf(j17));
                    }
                } catch (ClassCastException e16) {
                    vi.j.d("Matrix.FilePublisher", e16, "might be polluted - sp: %s, key: %s, value : %s", str2, str3, sharedPreferences.getAll().get(str3));
                }
            }
        }
        SharedPreferences.Editor editor = this.f436673b;
        if (editor != null) {
            editor.apply();
        }
    }

    public boolean a(String str) {
        HashMap map = this.f436674c;
        if (!map.containsKey(str)) {
            return false;
        }
        long jLongValue = ((Long) map.get(str)).longValue();
        if (jLongValue > 0 && System.currentTimeMillis() - jLongValue <= this.f436672a) {
            return true;
        }
        SharedPreferences.Editor editorRemove = this.f436673b.remove(str);
        if (editorRemove != null) {
            editorRemove.apply();
        }
        map.remove(str);
        return false;
    }

    public void b(String str, boolean z16) {
        SharedPreferences.Editor editorPutLong;
        if (str == null) {
            return;
        }
        HashMap map = this.f436674c;
        if (map.containsKey(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        map.put(str, Long.valueOf(jCurrentTimeMillis));
        if (!z16 || (editorPutLong = this.f436673b.putLong(str, jCurrentTimeMillis)) == null) {
            return;
        }
        editorPutLong.apply();
    }
}
