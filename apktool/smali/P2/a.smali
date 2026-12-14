.class public final LP2/a;
.super Ljava/lang/RuntimeException;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LR2/k;


# direct methods
.method public constructor <init>(Ljava/lang/String;LR2/k;)V
    .locals 1

    .line 1
    const-string v0, "encodedImage"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, LP2/a;->a:LR2/k;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()LR2/k;
    .locals 0

    .line 1
    iget-object p0, p0, LP2/a;->a:LR2/k;

    .line 2
    .line 3
    return-object p0
.end method
