.class public Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkContent;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DeepLinkContent"
.end annotation


# instance fields
.field public description:Ljava/lang/String;

.field final synthetic this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

.field public title:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkContent;->this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkContent;->title:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkContent;->description:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method
