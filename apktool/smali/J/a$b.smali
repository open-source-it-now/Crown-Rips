.class LJ/a$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ/a;->a(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LJ/j$c;

.field final synthetic b:I

.field final synthetic c:LJ/a;


# direct methods
.method constructor <init>(LJ/a;LJ/j$c;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ/a$b;->c:LJ/a;

    .line 2
    .line 3
    iput-object p2, p0, LJ/a$b;->a:LJ/j$c;

    .line 4
    .line 5
    iput p3, p0, LJ/a$b;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, LJ/a$b;->a:LJ/j$c;

    .line 2
    .line 3
    iget p0, p0, LJ/a$b;->b:I

    .line 4
    .line 5
    invoke-virtual {v0, p0}, LJ/j$c;->a(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
