.class public abstract LFa/b;
.super Lqa/a;


# instance fields
.field private final b:LFa/c;


# direct methods
.method public constructor <init>(ZLFa/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lqa/a;-><init>(Z)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LFa/b;->b:LFa/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b()LFa/c;
    .locals 0

    .line 1
    iget-object p0, p0, LFa/b;->b:LFa/c;

    .line 2
    .line 3
    return-object p0
.end method
