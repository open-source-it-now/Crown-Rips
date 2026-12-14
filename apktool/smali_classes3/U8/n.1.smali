.class public final LU8/n;
.super Lr9/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LL8/m;


# direct methods
.method public constructor <init>(LL8/m;)V
    .locals 1

    .line 1
    const-string v0, "target"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lr9/c;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LU8/n;->a:LL8/m;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public b()Lr9/b;
    .locals 0

    .line 1
    sget-object p0, Lr9/b;->b:Lr9/b;

    .line 2
    .line 3
    return-object p0
.end method
