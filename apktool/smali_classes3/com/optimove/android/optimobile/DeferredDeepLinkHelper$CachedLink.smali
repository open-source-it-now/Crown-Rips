.class Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "CachedLink"
.end annotation


# instance fields
.field private final url:Ljava/net/URL;

.field private final wasDeferred:Z


# direct methods
.method private constructor <init>(Ljava/net/URL;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;->url:Ljava/net/URL;

    .line 4
    iput-boolean p2, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;->wasDeferred:Z

    return-void
.end method

.method synthetic constructor <init>(Ljava/net/URL;ZLcom/optimove/android/optimobile/DeferredDeepLinkHelper$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;-><init>(Ljava/net/URL;Z)V

    return-void
.end method

.method static synthetic access$000(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;)Ljava/net/URL;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;->url:Ljava/net/URL;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic access$100(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;->wasDeferred:Z

    .line 2
    .line 3
    return p0
.end method
