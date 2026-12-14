.class public abstract LRa/e;
.super Lqa/a;


# instance fields
.field private final b:LRa/f;

.field private final c:I


# direct methods
.method public constructor <init>(ZLRa/f;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lqa/a;-><init>(Z)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRa/e;->b:LRa/f;

    .line 5
    .line 6
    invoke-virtual {p2}, LRa/f;->d()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, LRa/e;->c:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public b()LRa/f;
    .locals 0

    .line 1
    iget-object p0, p0, LRa/e;->b:LRa/f;

    .line 2
    .line 3
    return-object p0
.end method
