package yq1;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import v55.m0;

/* loaded from: classes11.dex */
public final /* synthetic */ class a$$a implements m0 {
    @Override // v55.m0
    public final Object a() {
        try {
            try {
                return Class.forName("android.support.v7.app.AppCompatActivity");
            } catch (ClassNotFoundException e16) {
                m2.s("Amoeba.UIPropertyUtils", e16.toString(), null);
                return a.f438677a;
            }
        } catch (ClassNotFoundException unused) {
            int i16 = AppCompatActivity.f4925d;
            return AppCompatActivity.class;
        }
    }
}
