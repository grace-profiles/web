description('Creates a View') {
    usage 'grace create-view [View Name]'
    argument name: 'View Name', description: 'The name of the View', required: true
    flag name: 'force', type: 'boolean', description: 'Whether to overwrite existing files', required: false
}

boolean overwrite = flag('force') ?: false

Map<String, Object> model = new HashMap<>()

String[] viewNames = args
for (String viewName : viewNames) {
    String extension = GrailsStringUtils.getFilenameExtension(viewName) ?: 'gsp'
    String viewFile = 'app/views/' + viewName + '.' + extension
    String viewTemplate = 'artifacts/views/View.' + extension

    model['viewName'] = viewName + '.' + extension
    model['path'] = viewFile

    render template: template(viewTemplate), destination: file(viewFile), model: model, overwrite: overwrite
}

true
