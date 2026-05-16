module.exports = {
  transpileDependencies: true,
  devServer: {
    port: 8081,
    proxy: {
      '/': {
        target: 'http://localhost:8080',
        changeOrigin: true
      }
    }
  }
}
