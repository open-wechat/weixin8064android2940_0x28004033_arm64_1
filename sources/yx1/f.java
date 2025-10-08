package yx1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import kotlin.jvm.internal.i;
import wq4.rw2;

/* loaded from: classes14.dex */
public final class f {
    public f(i iVar) {
    }

    public final rw2 a() {
        byte[] bArrA = gx1.c.a("mmkv_fuzzy_matched_bckup");
        if (bArrA != null) {
            if (!(bArrA.length == 0)) {
                rw2 rw2Var = new rw2();
                try {
                    rw2Var.parseFrom(bArrA);
                    return rw2Var;
                } catch (IOException e16) {
                    m2.n("HABBYGE-MALI.FuzzyMatchedBackup", e16, "FuzzyMatchedBackup, _read: %s", e16.getMessage());
                }
            }
        }
        return null;
    }

    public final void b(rw2 rw2Var) {
        if (rw2Var == null || rw2Var.f409361d.isEmpty()) {
            return;
        }
        try {
            byte[] byteArray = rw2Var.toByteArray();
            if (byteArray == null) {
                return;
            }
            gx1.c.d("mmkv_fuzzy_matched_bckup", byteArray);
        } catch (IOException e16) {
            m2.n("HABBYGE-MALI.FuzzyMatchedBackup", e16, "FuzzyMatchedBackup, _write: %s", e16.getMessage());
        }
    }
}
