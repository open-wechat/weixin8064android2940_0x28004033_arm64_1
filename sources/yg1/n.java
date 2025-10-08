package yg1;

import com.tencent.mm.sdk.platformtools.p2;
import com.tencent.mm.storage.i8;
import gf5.d0;
import gf5.f0;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f436613a = new n();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f436614b = oh5.h.a(m.f436612d);

    public final void a(String tag, f0 roamPackage) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(roamPackage, "roamPackage");
    }

    public final void b(String tag, ArrayList inserted) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(inserted, "inserted");
    }

    public final void c(String tag, String format, Object... args) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(args, "args");
        Object value = ((oh5.n) f436614b).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((p2) value).a(tag, format, Arrays.copyOf(args, args.length));
    }

    public final String d(i8 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return "svrId=" + msg.P0() + ", createTime=" + msg.getCreateTime() + ", type=" + msg.getType() + ", id=" + msg.getMsgId();
    }

    public final String e(d0 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return "svrId=" + msg.f239130m + ", createTime=" + msg.f239128h + ", type=" + msg.f239124d;
    }

    public final void f(String tag, String format, Object... args) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(args, "args");
        Object value = ((oh5.n) f436614b).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((p2) value).c(tag, format, Arrays.copyOf(args, args.length));
    }

    public final void g(String tag, long j16, String convId, e action, String log) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(convId, "convId");
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(log, "log");
        Object value = ((oh5.n) f436614b).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((p2) value).c(tag, "pkg=" + j16 + ", conv=" + convId + ", action=" + action + ", " + log, new Object[0]);
    }
}
