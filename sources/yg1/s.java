package yg1;

import android.content.Context;
import android.text.format.Time;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.wechat.aff.affroam.s0;
import java.util.List;
import qp4.m1;

/* loaded from: classes7.dex */
public abstract class s {
    public static final String a(long j16) {
        String str;
        Object string;
        Time time = new Time();
        time.set(j16);
        Time time2 = new Time();
        time2.setToNow();
        Context context = a3.f181960a;
        if (time.monthDay != time2.monthDay) {
            str = context.getString(R.string.fda) + ' ';
        } else {
            str = "";
        }
        if (m1.i()) {
            string = qp4.s.a("kk:mm", time);
        } else {
            StringBuilder sb6 = new StringBuilder();
            sb6.append((Object) m1.b(context, time.hour));
            sb6.append((Object) qp4.s.a("hh:mm", time));
            string = sb6.toString();
        }
        return str + string;
    }

    public static final String b(s0 s0Var) {
        String strK;
        kotlin.jvm.internal.o.g(s0Var, "<this>");
        long j16 = s0Var.f202586h;
        if (j16 < 102400) {
            String strJ = a3.j(R.string.mzs);
            kotlin.jvm.internal.o.d(strJ);
            return strJ;
        }
        String strE0 = x8.e0(j16);
        long j17 = s0Var.f202587i;
        if (j17 < 60000) {
            strK = a3.j(R.string.mwc);
            kotlin.jvm.internal.o.f(strK, "getString(...)");
        } else {
            long j18 = j17 / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
            if (j18 < 60) {
                strK = a3.k(R.string.mwd, Long.valueOf(j18));
                kotlin.jvm.internal.o.f(strK, "getString(...)");
            } else {
                strK = a3.k(R.string.mwb, Long.valueOf(Math.min(j18 / 60, 99L)));
                kotlin.jvm.internal.o.f(strK, "getString(...)");
            }
        }
        String strK2 = a3.k(R.string.mzr, strK, strE0);
        kotlin.jvm.internal.o.d(strK2);
        return strK2;
    }

    public static final String c(BackupRangeInfo backupRangeInfo, Context ctx) {
        String string;
        kotlin.jvm.internal.o.g(backupRangeInfo, "<this>");
        kotlin.jvm.internal.o.g(ctx, "ctx");
        int iOrdinal = backupRangeInfo.f87303d.ordinal();
        if (iOrdinal == 0) {
            string = ctx.getString(R.string.mvp);
        } else if (iOrdinal == 1) {
            List list = backupRangeInfo.f87304e;
            boolean zIsEmpty = list.isEmpty();
            List list2 = backupRangeInfo.f87305f;
            string = zIsEmpty ? ctx.getString(R.string.f48662mz0, Integer.valueOf(list2.size())) : list2.isEmpty() ? ctx.getString(R.string.f48663mz1, Integer.valueOf(list.size())) : ctx.getString(R.string.f48664mz2, Integer.valueOf(list.size()), Integer.valueOf(list2.size()));
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            string = ctx.getString(R.string.myt);
        }
        kotlin.jvm.internal.o.d(string);
        return string;
    }
}
