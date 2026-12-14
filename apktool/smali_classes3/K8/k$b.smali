.class public final LK8/k$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK8/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:LL8/H;

.field private final b:Z


# direct methods
.method public constructor <init>(LL8/H;Z)V
    .locals 1

    .line 1
    const-string v0, "ownerModuleDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LK8/k$b;->a:LL8/H;

    .line 10
    .line 11
    iput-boolean p2, p0, LK8/k$b;->b:Z

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()LL8/H;
    .locals 0

    .line 1
    iget-object p0, p0, LK8/k$b;->a:LL8/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LK8/k$b;->b:Z

    .line 2
    .line 3
    return p0
.end method
