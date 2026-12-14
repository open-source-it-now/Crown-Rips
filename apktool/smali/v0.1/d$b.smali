.class final Lv0/d$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private a:Lv0/c;


# direct methods
.method public constructor <init>(Lv0/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv0/d$b;->a:Lv0/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Lv0/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lv0/d$b;->a:Lv0/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(Lv0/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv0/d$b;->a:Lv0/c;

    .line 2
    .line 3
    return-void
.end method
