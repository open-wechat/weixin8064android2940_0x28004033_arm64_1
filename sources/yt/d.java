package yt;

import android.net.Uri;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import kotlin.Result;
import kotlin.ResultKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final c f439245e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f439246f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f439247g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f439248h;

    /* renamed from: i, reason: collision with root package name */
    public static final d f439249i;

    /* renamed from: m, reason: collision with root package name */
    public static final d f439250m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ d[] f439251n;

    /* renamed from: d, reason: collision with root package name */
    public final int f439252d;

    static {
        d dVar = new d(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, 10000);
        f439246f = dVar;
        d dVar2 = new d("EMBED_EXCERPT", 1, 312);
        f439247g = dVar2;
        d dVar3 = new d("EMBED_EXCERPT_FOR_COMMENT_SHARE", 2, 313);
        f439248h = dVar3;
        d dVar4 = new d("EMBED_EXCERPT_FOR_ADDED_INFO", 3, 314);
        f439249i = dVar4;
        d dVar5 = new d("EMBED_EXCERPT_FOR_UNDERLINE_COMMENT", 4, km.f31538e);
        f439250m = dVar5;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5};
        f439251n = dVarArr;
        wh5.b.a(dVarArr);
        f439245e = new c(null);
    }

    public d(String str, int i16, int i17) {
        this.f439252d = i17;
    }

    public static final d a(String url) {
        Object objM311constructorimpl;
        Object obj;
        Object obj2 = f439246f;
        f439245e.getClass();
        kotlin.jvm.internal.o.g(url, "url");
        try {
            Result.Companion companion = Result.INSTANCE;
            String queryParameter = Uri.parse(url).getQueryParameter("fromsharesource");
            if (queryParameter != null) {
                switch (queryParameter.hashCode()) {
                    case -1026963764:
                        if (!queryParameter.equals("underline")) {
                            obj = obj2;
                            break;
                        } else {
                            obj = f439247g;
                            break;
                        }
                    case 501138862:
                        if (!queryParameter.equals("addedinfo")) {
                            obj = obj2;
                            break;
                        } else {
                            obj = f439249i;
                            break;
                        }
                    case 950398559:
                        if (!queryParameter.equals(FFmpegMetadataRetriever.METADATA_KEY_COMMENT)) {
                            obj = obj2;
                            break;
                        } else {
                            obj = f439248h;
                            break;
                        }
                    case 1642146323:
                        if (!queryParameter.equals("underlinecomment")) {
                            obj = obj2;
                            break;
                        } else {
                            obj = f439250m;
                            break;
                        }
                    default:
                        obj = obj2;
                        break;
                }
                objM311constructorimpl = Result.m311constructorimpl(obj);
            } else {
                obj = obj2;
                objM311constructorimpl = Result.m311constructorimpl(obj);
            }
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (!Result.m317isFailureimpl(objM311constructorimpl)) {
            obj2 = objM311constructorimpl;
        }
        d dVar = (d) obj2;
        com.tencent.mm.sdk.platformtools.m2.j("BrandEmbedExcerptOpenArticleScene", "getEmbedExcerptSceneWithUrl: " + url + ", scene=" + dVar.f439252d, null);
        return dVar;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f439251n.clone();
    }
}
