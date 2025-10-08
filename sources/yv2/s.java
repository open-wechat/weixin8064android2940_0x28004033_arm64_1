package yv2;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class s implements ip.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f440035a;

    public s(t tVar, com.tencent.mm.ipcinvoker.r rVar) {
        this.f440035a = rVar;
    }

    @Override // ip.b
    public void a(String str, String str2, boolean z16) {
        m2.j("RichGameTabWidget", "onTaskFinished url:%s, save_path:%s", str, str2);
        this.f440035a.a(new IPCBoolean(true));
    }

    @Override // ip.b
    public void b(String str, int i16, boolean z16) {
        m2.e("RichGameTabWidget", "onTaskFinished Failed url:%s, err_code:%s", str, Integer.valueOf(i16));
        this.f440035a.a(new IPCBoolean(false));
    }

    @Override // ip.b
    public void c(String str, long j16, long j17) {
    }
}
