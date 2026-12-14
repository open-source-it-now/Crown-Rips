.class public final LV7/w$c;
.super LV7/w;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV7/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private final c:Ljava/util/Date;


# direct methods
.method public constructor <init>(Ljava/util/Date;LV7/v;)V
    .locals 1

    .line 1
    const-string v0, "commitTime"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p2, v0}, LV7/w;-><init>(LV7/v;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, LV7/w$c;->c:Ljava/util/Date;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final b()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/w$c;->c:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method
