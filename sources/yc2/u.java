package yc2;

import android.text.TextUtils;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public long f434564a;

    /* renamed from: b, reason: collision with root package name */
    public long f434565b;

    public final void a(String adVideoId) {
        kotlin.jvm.internal.o.g(adVideoId, "adVideoId");
        if (TextUtils.isEmpty(adVideoId)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderAdVideoReporter", "reportLivingVideoExit return for adVideoId:".concat(adVideoId), null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderAdVideoReporter", "reportLivingVideoExit return for livingVideoEnter:0", null);
        }
    }
}
