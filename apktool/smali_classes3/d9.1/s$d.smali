.class public final Ld9/s$d;
.super Ld9/s;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld9/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field private final j:Lt9/e;


# direct methods
.method public constructor <init>(Lt9/e;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Ld9/s;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Ld9/s$d;->j:Lt9/e;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final i()Lt9/e;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/s$d;->j:Lt9/e;

    .line 2
    .line 3
    return-object p0
.end method
