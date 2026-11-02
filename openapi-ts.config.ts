export default {
  input: './apps/todo-list-be/api/openapi.json',
  output: {
    clean: true,
    path: './libs/core/models',
    fileName: {
      name:  'api-shema',
      suffix: ''
    }
  },
  plugins: [
    '@hey-api/typescript'
  ]
};
