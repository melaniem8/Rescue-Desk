import '@mdi/font/css/materialdesignicons.css'
import 'vuetify/styles'
import { createVuetify } from 'vuetify'

const navStyle = {
    color: 'grey-darken-4',
    theme: 'dark'
}

export default createVuetify({
    defaults: {
        VNavigationDrawer: navStyle,
        VAppBar: navStyle
    }
})
