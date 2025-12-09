from mcp.server.fastmcp import FastMCP
mcp=FastMCP(
    name="firas",

)


@mcp.tool()
def main(name):
    return f"Hello {name}!"


if __name__ == "__main__":
    mcp.run(transport="stdio")
