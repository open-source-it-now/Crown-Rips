.class public final Li7/m;
.super Li7/l;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final d:Lr7/d;


# direct methods
.method public constructor <init>(Lr7/d;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "thisType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "name"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p2}, Li7/l;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Li7/m;->d:Lr7/d;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final d()Lr7/d;
    .locals 0

    .line 1
    iget-object p0, p0, Li7/m;->d:Lr7/d;

    .line 2
    .line 3
    return-object p0
.end method
