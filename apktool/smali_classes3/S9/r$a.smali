.class final LS9/r$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LP9/h0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS9/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field public final a:LS9/r;

.field public b:J

.field public final c:Ljava/lang/Object;

.field public final d:Lo8/c;


# direct methods
.method public constructor <init>(LS9/r;JLjava/lang/Object;Lo8/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS9/r$a;->a:LS9/r;

    .line 5
    .line 6
    iput-wide p2, p0, LS9/r$a;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LS9/r$a;->c:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p5, p0, LS9/r$a;->d:Lo8/c;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, LS9/r$a;->a:LS9/r;

    .line 2
    .line 3
    invoke-static {v0, p0}, LS9/r;->m(LS9/r;LS9/r$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
